public class WorkloadItem {

	private int id;
	private int hours;
	private String type;
	private Course course;
	private Teacher teacher;

	public Course getCourse() {
		return this.course;
	}

	public int getHours() {
		return this.hours;
	}

}
