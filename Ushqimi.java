public class Ushqimi extends Sherbimi{
	private Tipi tipi;
	
	public Ushqimi(String emri, double cmimi, Tipi tipi) throws HolidayException{
		super(emri,cmimi);
		this.tipi = tipi;
	}
	
	public Tipi getTipi(){
		return tipi;
	}
}