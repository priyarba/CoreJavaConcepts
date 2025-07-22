package InterfaceConcept_19;

public class TestHospital_48 {

	public static void main(String[] args) {

		FortisHospital_47 fh=new FortisHospital_47();
		fh.cardioServices();
		fh.dentalServices();
		fh.dermaServices();
		fh.medicalTraining();
		fh.emergencyServices();
		
		USMedical_44.billing(); // static method
		//It cannot be called from Fortis, since the method is static. To call it from the fortis class, use method hiding
		FortisHospital_47.billing(); // Static methods should be called by class name
		fh.medicalInsurance();//Inherited Method
		System.out.println(USMedical_44.MIN_FEE);//100
		System.out.println(FortisHospital_47.MIN_FEE);//50
		
		//WHO- Grand parent
		fh.covidVaccination();
		
		//USMedical us=new USMedical(); //not allowed
		//Cannot create an object of interface.
		
		//Top casting:
		//Child class object can be referred by parent interface reference variable.
		USMedical_44 us=new FortisHospital_47();
		//EG: WebDriver driver=new ChromeDriver();
		
		us.physioServices();
		us.dentalServices();
		us.oncologyServices();
		us.emergencyServices();
		us.medicalInsurance();
		
		us.covidVaccination();//WHO-- grandParent
		
		//Downcasting:
		//Parent Interface referred by child class reference variable -- Not allowed at compile time itself
		//FortisHospital f1=new USMedical(); //Cannot instantiate the type USMedical
		
		//Add new Parent class Medical
		fh.medicalNews();//Medical
		fh.medicalRD(); //FH
	}

}
