package cloud.exo.digiconnect.constants;

import org.slf4j.Marker;
import org.slf4j.MarkerFactory;

public final class LogMarkers {
	// ========================= MARQUEURS PRINCIPAUX ==============================
	public static final Marker DATABASE = MarkerFactory.getMarker("DATABASE");
	public static final Marker HTTP = MarkerFactory.getMarker("HTTP");
	public static final Marker BUSINESS = MarkerFactory.getMarker("BUSINESS");
	
	// ========================= MARQUEURS SECONDAIRES ==============================
	public static final Marker DB_QUERY = MarkerFactory.getMarker("DB_QUERY");
	public static final Marker DB_TRANSACTION = MarkerFactory.getMarker("DB_TRANSACTION");
	
	public static final Marker HTTP_REQUEST = MarkerFactory.getMarker("HTTP_REQUEST");
	public static final Marker HTTP_RESPONSE = MarkerFactory.getMarker("HTTP_RESPONSE");
	
	
	public static final Marker USER_OPERATION = MarkerFactory.getMarker("USER_OPERATION");
	
	
	static {
		DB_QUERY.add(DATABASE);
		DB_TRANSACTION.add(DATABASE);
		
		HTTP_REQUEST.add(HTTP);
		HTTP_RESPONSE.add(HTTP);
		
		USER_OPERATION.add(BUSINESS);
		
		
	}
	
	private LogMarkers() {
		throw new UnsupportedOperationException("Classe utilitaire ne pas l'instancier");
	}

}
