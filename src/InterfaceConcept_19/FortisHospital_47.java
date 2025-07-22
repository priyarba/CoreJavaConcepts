package InterfaceConcept_19;

public class FortisHospital_47 extends Medical_50 implements USMedical_44, UKMedical_45, IndianMedical_46{

	static final int MIN_FEE=50; // Class variables are not static and final by default
	//US
	@Override
	public void physioServices() {
		System.out.println("FH--physioServices");
	}

	@Override
	public void oncologyServices() {
		System.out.println("FH--oncologyServices");
	}

	@Override
	public void dentalServices() {
		System.out.println("FH--dentalServices");
	}

	//UK
	@Override
	public void entServices() {
		System.out.println("FH--entServices");
	}

	@Override
	public void pediaServices() {
		System.out.println("FH--pediaServices");
	}

	@Override
	public void dermaServices() {
		System.out.println("FH--dermaServices");
	}

	//Indian
	@Override
	public void cardioServices() {
		System.out.println("FH--cardioServices");
	}

	@Override
	public void orthoServices() {
		System.out.println("FH--orthoServices");
	}

	@Override
	public void neuroServices() {
		System.out.println("FH--neuroServices");
	}
	
	//Individual:
	public void medicalTraining() {
		System.out.println("FH--neuroServices");
	}
	
	public void pathologyServices() {
		System.out.println("FH--pathologyServices");
	}

	//Common method
	@Override
	public void emergencyServices() {
		System.out.println("FH--emergencyServices");
	}
	
	//Method Hiding
	public static void billing() { //Static method cannot be overridden
		System.out.println("FH -- billing");
	}
	
	//trying to override default method of interface: replace default to public
	@Override
	public void medicalInsurance() {
		System.out.println("FH--Medical Insurance");
	}

	//WHO
	@Override
	public void covidVaccination() {
		System.out.println("FH--covidVaccination");
		
	}
	
	//Medical
	@Override
	public void medicalRD() {
		System.out.println("FH--RD");
	}

}
