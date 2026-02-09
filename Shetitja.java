public class Shetitja extends Sherbimi{
	private String destinacioni;
	
	public Shetitja(String emri, double cmimi, String destinacioni) throws HolidayException {
		super(emri,cmimi);
		if(destinacioni == null || destinacioni.trim().isEmpty()){
			throw new HolidayException("destinacioni nuk mund te jete i zbrazet");
		}
		this.destinacioni = destinacioni;
	}
	
	public String getDestinacioni(){
		return destinacioni;
	}
}