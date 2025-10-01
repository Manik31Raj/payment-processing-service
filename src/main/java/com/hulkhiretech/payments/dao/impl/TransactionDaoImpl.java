package com.hulkhiretech.payments.dao.impl;

import com.hulkhiretech.payments.dao.interfaces.TransactionDao;
import com.hulkhiretech.payments.entity.TransactionEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Slf4j
@Repository
public class TransactionDaoImpl implements TransactionDao {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    private static final String INSERT_SQL = """
        INSERT INTO `Transaction` (
            userId,
            paymentMethodId,
            providerId,
            paymentTypeId,
            txnStatusId,
            amount,
            currency,
            merchantTransactionReference,
            txnReference
       
        ) VALUES (
            :userId,
            :paymentMethodId,
            :providerId,
            :paymentTypeId,
            :txnStatusId,
            :amount,
            :currency,
            :merchantTransactionReference,
            :txnReference
           
        )
        """;
    @Override
    public Integer insertTransaction(TransactionEntity txn) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        BeanPropertySqlParameterSource params=new BeanPropertySqlParameterSource(txn);
        jdbcTemplate.update(INSERT_SQL,
                params,
                keyHolder,
                new String[]{"id"});
        txn.setId(keyHolder.getKey().intValue());
        log.info("Inserted Transaction with ID: {}", keyHolder.getKey().intValue());

        return keyHolder.getKey().intValue();
    }

    @Override
    public TransactionEntity getTransactionByReference(String txnReference) {
        log.info("Fetching Transaction with txnReference: {}", txnReference);

        String sql = "SELECT * FROM Transaction WHERE txnReference = :txnReference";

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("txnReference", txnReference);

        TransactionEntity txnEntity = jdbcTemplate.queryForObject(
                sql,
                params,
                new BeanPropertyRowMapper<>(TransactionEntity.class)
        );
        log.info("Fetched Transaction: {}", txnEntity);

        return txnEntity;
    }

    @Override
    public Integer updateTransactionDetailByTxnReference(TransactionEntity txn) {
        log.info("Inside updateTransactionDetailByTxnReference with txn: {}", txn);
        String sql = """
             UPDATE `Transaction` SET
             txnStatusId = :txnStatusId,
             providerReference = :providerReference
             WHERE txnReference = :txnReference
             """;

        log.info("Updating Transaction with txnReference: {}", txn.getTxnReference());

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("txnStatusId", txn.getTxnStatusId())
                .addValue("providerReference", txn.getProviderReference())
                .addValue("txnReference", txn.getTxnReference());

        log.info("Parameters: {}", params.getValues());

        return jdbcTemplate.update(sql, params);
    }

    @Override
    public TransactionEntity getTransactionByProviderReference(
            String providerReference, int providerId) {
        log.info("Fetching transaction with providerReference: {} and providerId: {}",
                providerReference, providerId);

        String sql = "SELECT * FROM payments.`Transaction` "
                + "WHERE providerReference = :providerReference "
                + "AND providerId = :providerId";

        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("providerReference", providerReference);
        params.addValue("providerId", providerId);

        TransactionEntity txnEntity = jdbcTemplate.queryForObject(
                sql,
                params,
                new BeanPropertyRowMapper<>(TransactionEntity.class));

        log.info("Fetched transaction entity: {}", txnEntity);
        return txnEntity;
    }
}
