package com.test1;

public class EDMOutageBusinessContinuity {
	private long continuityId;
	private long outageId;
	private String continuityPlanName;
	private String criticalService;
	private String fallbackService;
	private String alternateRepository;
	private String failoverInitiatedTime;
	private String failoverCompletedTime;
	private long recoveryTimeObjectiveMinutes;
	private long recoveryPointObjectiveMinutes;
	private long actualRecoveryTimeMinutes;

	public EDMOutageBusinessContinuity() {

	}

	public EDMOutageBusinessContinuity(long continuityId, long outageId, String continuityPlanName,
			String criticalService, String fallbackService, String alternateRepository, String failoverInitiatedTime,
			String failoverCompletedTime, long recoveryTimeObjectiveMinutes, long recoveryPointObjectiveMinutes,
			long actualRecoveryTimeMinutes) {
		super();
		this.continuityId = continuityId;
		this.outageId = outageId;
		this.continuityPlanName = continuityPlanName;
		this.criticalService = criticalService;
		this.fallbackService = fallbackService;
		this.alternateRepository = alternateRepository;
		this.failoverInitiatedTime = failoverInitiatedTime;
		this.failoverCompletedTime = failoverCompletedTime;
		this.recoveryTimeObjectiveMinutes = recoveryTimeObjectiveMinutes;
		this.recoveryPointObjectiveMinutes = recoveryPointObjectiveMinutes;
		this.actualRecoveryTimeMinutes = actualRecoveryTimeMinutes;
	}

	public long getContinuityId() {
		return continuityId;
	}

	public void setContinuityId(long continuityId) {
		this.continuityId = continuityId;
	}

	public long getOutageId() {
		return outageId;
	}

	public void setOutageId(long outageId) {
		this.outageId = outageId;
	}

	public String getContinuityPlanName() {
		return continuityPlanName;
	}

	public void setContinuityPlanName(String continuityPlanName) {
		this.continuityPlanName = continuityPlanName;
	}

	public String getCriticalService() {
		return criticalService;
	}

	public void setCriticalService(String criticalService) {
		this.criticalService = criticalService;
	}

	public String getFallbackService() {
		return fallbackService;
	}

	public void setFallbackService(String fallbackService) {
		this.fallbackService = fallbackService;
	}

	public String getAlternateRepository() {
		return alternateRepository;
	}

	public void setAlternateRepository(String alternateRepository) {
		this.alternateRepository = alternateRepository;
	}

	public String getFailoverInitiatedTime() {
		return failoverInitiatedTime;
	}

	public void setFailoverInitiatedTime(String failoverInitiatedTime) {
		this.failoverInitiatedTime = failoverInitiatedTime;
	}

	public String getFailoverCompletedTime() {
		return failoverCompletedTime;
	}

	public void setFailoverCompletedTime(String failoverCompletedTime) {
		this.failoverCompletedTime = failoverCompletedTime;
	}

	public long getRecoveryTimeObjectiveMinutes() {
		return recoveryTimeObjectiveMinutes;
	}

	public void setRecoveryTimeObjectiveMinutes(long recoveryTimeObjectiveMinutes) {
		this.recoveryTimeObjectiveMinutes = recoveryTimeObjectiveMinutes;
	}

	public long getRecoveryPointObjectiveMinutes() {
		return recoveryPointObjectiveMinutes;
	}

	public void setRecoveryPointObjectiveMinutes(long recoveryPointObjectiveMinutes) {
		this.recoveryPointObjectiveMinutes = recoveryPointObjectiveMinutes;
	}

	public long getActualRecoveryTimeMinutes() {
		return actualRecoveryTimeMinutes;
	}

	public void setActualRecoveryTimeMinutes(long actualRecoveryTimeMinutes) {
		this.actualRecoveryTimeMinutes = actualRecoveryTimeMinutes;
	}

}
