package cons;

public class Ecole {
	
	private int CampusId;
	private int StudentCount;
	private String NameCampus;
	private String CampusDept;
	private int CampusStudent; 
	
	
	
	
	Ecole(int campusId, int studentCount, String namecampus, String campusdept ,int campusstudent){
		
		CampusId = campusId;
		StudentCount = studentCount;
		NameCampus =namecampus;
		CampusDept=campusdept;
		CampusStudent=campusstudent;
	}
	
	Ecole(int campusId){
		CampusId = campusId;
	}
	
	public int getCampusId() {
		return CampusId;
	}
	
	void SetCampusId( int CampusId){
		this.CampusId = CampusId;
		
	}

}
