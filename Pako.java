import java.util.*;
public class Pako{
	private String emri;
	private Akomodimi akomodimi;
	private int nrMysafireve;
	private List<Sherbimi> sherbimet;
	
	public Pako(String emri, Akomodimi akomodimi, int nrMysafireve) throws HolidayException{
		if(emri == null || emri.trim().isEmpty()){
			throw new HolidayException("sbon emri me kan empty!!!");
		}
		this.emri = emri;
		if(akomodimi == null){
			throw new HolidayException("sbon akomodimi me kan empty!!!");
		}
		this.akomodimi = akomodimi;
		if(nrMysafireve < akomodimi.getKapaciteti()/2){
			throw new HolidayException("sbon nrmysafir me kan less se 1/2 kapaciteti!!!");
		}
		this.nrMysafireve = nrMysafireve;
		sherbimet = new ArrayList<>();
	}
	
	public void shtoSherbimin(Sherbimi sh) throws HolidayException{
		if(sherbimet.contains(sh)){
			throw new HolidayException("sherbimi ekziston");
		}
		sherbimet.add(sh);
	}
	
	public double kalkuloCmimin(){
		double total = 0;
		boolean ushqimiGjysem = true;
		
		for(int i = 0; i < sherbimet.size(); i++){
			Sherbimi sh = sherbimet.get(i);
			total += sh.getCmimi()*nrMysafireve;
			
			if(sh instanceof Ushqimi u){
				if(u.getTipi() != Tipi.GJYSME_PANSION){
					ushqimiGjysem = false;
				}
			}else{
				ushqimiGjysem = false;
			}
		}
		if(ushqimiGjysem && !sherbimet.isEmpty()){
			total = total * 0.8;
		}
		return total;
	}
	
	public void printo(){
		System.out.println(emri + " - " + akomodimi + " : " + nrMysafireve);
		for(int i = 0; i < sherbimet.size(); i++){
			System.out.println(sherbimet.get(i));
		}
	System.out.println("Totali: {" + kalkuloCmimin() + "}");
	}
	
	
	public static void main(String[]args){
		try{
			Akomodimi a1 = new Akomodimi("A123" , 5);
			Pako p1 = new Pako("Jezerc-Ferizaj", a1, 4);
			
			Ushqimi u1 = new Ushqimi("Mish me sos t bardh", 4.5, Tipi.GJYSME_PANSION);
			Shetitja she1 = new Shetitja("DreamCity", 150.75, "Ferizaj-Qender");
			
			p1.shtoSherbimin(u1);
			p1.shtoSherbimin(she1);
			
			p1.printo();
		}
		catch(HolidayException ex){
			System.out.println(ex.getMessage());
		}
	}
}