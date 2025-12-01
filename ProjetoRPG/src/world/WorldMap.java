package world;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class WorldMap {
    private List<Location> locations;
    private Random random;
    
    public WorldMap() {
        this.random = new Random();
        this.locations = new ArrayList<>();
        initializeLocations();
    }
    
    private void initializeLocations() {
        locations.add(new Location("Floresta Sombria", 
            "Uma floresta densa e misteriosa com árvores antigas."));
        locations.add(new Location("Vila dos Camponeses", 
            "Uma vila pacata com casas simples e habitantes amigáveis."));
        locations.add(new Location("Montanha do Dragão", 
            "Picos nevados onde dizem habitar um dragão ancestral."));
        locations.add(new Location("Ruínas Antigas", 
            "Restos de uma civilização esquecida, cheia de segredos."));
        locations.add(new Location("Lago Cristalino", 
            "Um lago de águas transparentes com propriedades mágicas."));
        locations.add(new Location("Caverna dos Mistérios", 
            "Uma caverna escura que esconde tesouros e perigos."));
        locations.add(new Location("Planície dos Ventos", 
            "Vastas planícies onde o vento sopra eternamente."));
        locations.add(new Location("Cidade Real", 
            "A capital do reino, com castelo e mercados movimentados."));
    }
    
    public Location explore() {
        return locations.get(random.nextInt(locations.size()));
    }
    
    public List<Location> getLocations() {
        return new ArrayList<>(locations);
    }
}