package semana09;
import java.util.HashSet;
import java.util.Set;

public class semana09x01 {
public static void main(String[]args) {
	Set<String> usuariosunicos = new HashSet<>();
	
	usuariosunicos.add("ana");
	usuariosunicos.add("antoni");
	usuariosunicos.add("ana");
	usuariosunicos.add("carlos");
	usuariosunicos.add("homero");
	usuariosunicos.add("yooo");
	usuariosunicos.add("carlos");
	
	System.out.println("¿contiene a ana: ?" + usuariosunicos.contains("pedro"));
	
	System.out.println("usuarios registrados: " + usuariosunicos);
	
}
}
