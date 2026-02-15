package core;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Хранилище спутниковых группировок (CRUD).
 * Пока данные хранятся в памяти; в дальнейшем будет реализована работа с БД.
 */
@Repository
public class ConstellationRepository {
    private final Map<String, SatelliteConstellation> constellations = new HashMap<>();

    public SatelliteConstellation save(SatelliteConstellation constellation) {
        if (constellation != null && constellation.getConstellationName() != null) {
            constellations.put(constellation.getConstellationName(), constellation);
        }
        return constellation;
    }

    public Optional<SatelliteConstellation> findByName(String name) {
        return Optional.ofNullable(constellations.get(name));
    }

    public Map<String, SatelliteConstellation> findAll() {
        return new HashMap<>(constellations);
    }

    public void deleteByName(String name) {
        constellations.remove(name);
    }

    public boolean existsByName(String name) {
        return constellations.containsKey(name);
    }
}
