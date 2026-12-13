package integracion.entityManagerFactory;

import javax.persistence.EntityManagerFactory;

public abstract class SingEntityManagerFactory {

	private static SingEntityManagerFactory instance;

	public synchronized static SingEntityManagerFactory getInstance() {
		if (instance == null)
			instance = new SingEntityManagerFactoryImp();
		return instance;
	}

	public abstract EntityManagerFactory getEntityManagerFactory();
}
