package com.ctrip.framework.apollo.audit.repository;

import com.ctrip.framework.apollo.audit.entity.ApolloAuditLog;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface ApolloAuditLogRepository extends JpaRepository<ApolloAuditLog, Long> {
  
  List<ApolloAuditLog> findByTraceIdOrderByDataChangeCreatedTimeDesc(String traceId);
  
  List<ApolloAuditLog> findByOpName(String opName, Pageable pageable);
  
  List<ApolloAuditLog> findByOpNameAndDataChangeCreatedTimeBetween(String opName, Date startDate, Date endDate, Pageable pageable);
}
package com.ctrip.framework.apollo.audit.repository;

import com.ctrip.framework.apollo.audit.entity.ApolloAuditLog;
import java.util.Date;
import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApolloAuditLogRepository extends JpaRepository<ApolloAuditLog, Long> {

  List<ApolloAuditLog> findByTraceIdOrderByDataChangeCreatedTimeDesc(String traceId);

  List<ApolloAuditLog> findByOpName(String opName, Pageable pageable);

  List<ApolloAuditLog> findByOpNameAndDataChangeCreatedTimeBetween(String opName, Date startDate, Date endDate, Pageable pageable);
}
package com.ctrip.framework.apollo.audit.repository;

import com.ctrip.framework.apollo.audit.entity.ApolloAuditLog;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface ApolloAuditLogRepository extends JpaRepository<ApolloAuditLog, Long> {
  
  List<ApolloAuditLog> findByTraceIdOrderByDataChangeCreatedTimeDesc(String traceId);
  
  List<ApolloAuditLog> findByOpName(String opName, Pageable pageable);
  
  List<ApolloAuditLog> findByOpNameAndDataChangeCreatedTimeBetween(String opName, Date startDate, Date endDate, Pageable pageable);
}
package com.ctrip.framework.apollo.audit.repository;

import com.ctrip.framework.apollo.audit.entity.ApolloAuditLog;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface ApolloAuditLogRepository extends JpaRepository<ApolloAuditLog, Long> {
  
  List<ApolloAuditLog> findByTraceIdOrderByDataChangeCreatedTimeDesc(String traceId);
  
  List<ApolloAuditLog> findByOpName(String opName, Pageable pageable);
  
  List<ApolloAuditLog> findByOpNameAndDataChangeCreatedTimeBetween(String opName, Date startDate, Date endDate, Pageable pageable);
}
package com.ctrip.framework.apollo.audit.repository;

import com.ctrip.framework.apollo.audit.entity.ApolloAuditLog;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface ApolloAuditLogRepository extends JpaRepository<ApolloAuditLog, Long> {
  
  List<ApolloAuditLog> findByTraceIdOrderByDataChangeCreatedTimeDesc(String traceId);
  
  List<ApolloAuditLog> findByOpName(String opName, Pageable pageable);
  
  List<ApolloAuditLog> findByOpNameAndDataChangeCreatedTimeBetween(String opName, Date startDate, Date endDate, Pageable pageable);
}