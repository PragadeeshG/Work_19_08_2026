package com.test1;

public class EDMOutageRootCauseAnalysis {
	private long rootCauseAnalysisId;
	private long outageId;
	private String rootCauseCategory;
	private String rootCauseDescription;
	private String affectedComponent;
	private String failurePoint;
	private String dependencyFailure;
	private String configurationIssue;
	private String infrastructureIssue;
	private String applicationIssue;
	private String analysisPerformedBy;
	private String analysisDate;
	private String correctiveAction;

	public EDMOutageRootCauseAnalysis() {

	}

	public EDMOutageRootCauseAnalysis(long rootCauseAnalysisId, long outageId, String rootCauseCategory,
			String rootCauseDescription, String affectedComponent, String failurePoint, String dependencyFailure,
			String configurationIssue, String infrastructureIssue, String applicationIssue, String analysisPerformedBy,
			String analysisDate, String correctiveAction) {
		super();
		this.rootCauseAnalysisId = rootCauseAnalysisId;
		this.outageId = outageId;
		this.rootCauseCategory = rootCauseCategory;
		this.rootCauseDescription = rootCauseDescription;
		this.affectedComponent = affectedComponent;
		this.failurePoint = failurePoint;
		this.dependencyFailure = dependencyFailure;
		this.configurationIssue = configurationIssue;
		this.infrastructureIssue = infrastructureIssue;
		this.applicationIssue = applicationIssue;
		this.analysisPerformedBy = analysisPerformedBy;
		this.analysisDate = analysisDate;
		this.correctiveAction = correctiveAction;
	}

	public long getRootCauseAnalysisId() {
		return rootCauseAnalysisId;
	}

	public void setRootCauseAnalysisId(long rootCauseAnalysisId) {
		this.rootCauseAnalysisId = rootCauseAnalysisId;
	}

	public long getOutageId() {
		return outageId;
	}

	public void setOutageId(long outageId) {
		this.outageId = outageId;
	}

	public String getRootCauseCategory() {
		return rootCauseCategory;
	}

	public void setRootCauseCategory(String rootCauseCategory) {
		this.rootCauseCategory = rootCauseCategory;
	}

	public String getRootCauseDescription() {
		return rootCauseDescription;
	}

	public void setRootCauseDescription(String rootCauseDescription) {
		this.rootCauseDescription = rootCauseDescription;
	}

	public String getAffectedComponent() {
		return affectedComponent;
	}

	public void setAffectedComponent(String affectedComponent) {
		this.affectedComponent = affectedComponent;
	}

	public String getFailurePoint() {
		return failurePoint;
	}

	public void setFailurePoint(String failurePoint) {
		this.failurePoint = failurePoint;
	}

	public String getDependencyFailure() {
		return dependencyFailure;
	}

	public void setDependencyFailure(String dependencyFailure) {
		this.dependencyFailure = dependencyFailure;
	}

	public String getConfigurationIssue() {
		return configurationIssue;
	}

	public void setConfigurationIssue(String configurationIssue) {
		this.configurationIssue = configurationIssue;
	}

	public String getInfrastructureIssue() {
		return infrastructureIssue;
	}

	public void setInfrastructureIssue(String infrastructureIssue) {
		this.infrastructureIssue = infrastructureIssue;
	}

	public String getApplicationIssue() {
		return applicationIssue;
	}

	public void setApplicationIssue(String applicationIssue) {
		this.applicationIssue = applicationIssue;
	}

	public String getAnalysisPerformedBy() {
		return analysisPerformedBy;
	}

	public void setAnalysisPerformedBy(String analysisPerformedBy) {
		this.analysisPerformedBy = analysisPerformedBy;
	}

	public String getAnalysisDate() {
		return analysisDate;
	}

	public void setAnalysisDate(String analysisDate) {
		this.analysisDate = analysisDate;
	}

	public String getCorrectiveAction() {
		return correctiveAction;
	}

	public void setCorrectiveAction(String correctiveAction) {
		this.correctiveAction = correctiveAction;
	}

}
