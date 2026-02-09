public abstract class Sherbimi {
	protected String emri;
	protected double cmimi;
	
	public Sherbimi(String emri, double cmimi) throws HolidayException{
		if(emri == null || emri.trim().isEmpty()){
			throw new HolidayException("emri sduhet te jete empty!");
		}
		this.emri = emri;
		if(cmimi < 0){
			throw new HolidayException("cmimi duhet te kete vlere pozitive");
		}
		this.cmimi = cmimi;
	}
	
	public String getEmri(){
		return emri;
	}
	public double getCmimi(){
		return cmimi;
	}
	public void setCmimi(double cmimi) throws HolidayException{
		if(cmimi < 0){
			throw new HolidayException("cmimi duhet te kete vlere pozitive");
		}
		this.cmimi = cmimi;
	}
	
	public String toString(){
		return "{ "+this.getClass().getSimpleName()+" } " + emri + " : " + cmimi;
	}
	
	public boolean equals(Object obj){
		if(obj instanceof Sherbimi sh){
			return this.emri.equals(sh.getEmri());
		}
		return false;
	}
}