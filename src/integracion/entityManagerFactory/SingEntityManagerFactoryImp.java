package integracion.entityManagerFactory;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class SingEntityManagerFactoryImp extends SingEntityManagerFactory {
	
	private static EntityManagerFactory emf;

	@Override
	public EntityManagerFactory getEntityManagerFactory() {
		if (emf == null)
			emf = Persistence.createEntityManagerFactory("PizzeriaJPA");
		//else if (!emf.isOpen())
			//emf = Persistence.createEntityManagerFactory("PizzeriaJPA");
		return emf;
	}

	public void finalize() {
		emf.close();
	}

}
