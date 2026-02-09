public class Akomodimi {
	private String shifra;
	private int kapaciteti;
	
	public Akomodimi(String shifra, int kapaciteti) throws HolidayException{
		if(shifra == null || shifra.trim().isEmpty()){
			throw new HolidayException("shifra eshte null apo empty. try again.");
		}
		this.shifra = shifra;
		if(kapaciteti < 2 && kapaciteti > 6){
			throw new HolidayException("kapaciteti duhet te jete ne mes 2-6");
		}
		this.kapaciteti = kapaciteti;
	}
	
	public String getShifra(){
		return shifra;
	}
	public int getKapaciteti(){
		return kapaciteti;
	}
	public void setKapaciteti() throws HolidayException{
		if(kapaciteti < 2 && kapaciteti > 6){
			throw new HolidayException("kapaciteti duhet te jete ne mes 2-6");
		}
		this.kapaciteti = kapaciteti;
	}
}