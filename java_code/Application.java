public class Application {

	private int id;
	private String status;
	private Date createdDate;
	private String comment;
	private Teacher teacher;
	private Course course;
	private Administrator administrator;

	public void submit() {
		// TODO - implement Application.submit
		throw new UnsupportedOperationException();
	}

	public void approve() {
		// TODO - implement Application.approve
		throw new UnsupportedOperationException();
	}

	/**
	 * 
	 * @param reason
	 */
	public void reject(String reason) {
		// TODO - implement Application.reject
		throw new UnsupportedOperationException();
	}

	public String getStatus() {
		return this.status;
	}

}
