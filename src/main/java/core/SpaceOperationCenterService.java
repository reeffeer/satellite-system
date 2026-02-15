package core;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

/**
 * Сервис управления операциями с группировками спутников.
 * Зависит от ConstellationRepository (Dependency Inversion).
 */
@Service
public class SpaceOperationCenterService {
    private final ConstellationRepository constellationRepository;

    public SpaceOperationCenterService(ConstellationRepository constellationRepository) {
        this.constellationRepository = constellationRepository;
    }

    /**
     * Создаёт группировку и сохраняет её в репозитории.
     */
    public SatelliteConstellation createAndSaveConstellation(String name) {
        SatelliteConstellation constellation = new SatelliteConstellation(name);
        constellationRepository.save(constellation);
        System.out.println("Сохранена группировка: " + name);
        return constellation;
    }

    /**
     * Добавляет спутник в группировку по имени.
     */
    public void addSatelliteToConstellation(String constellationName, Satellite satellite) {
        Optional<SatelliteConstellation> opt = constellationRepository.findByName(constellationName);
        if (opt.isPresent()) {
            opt.get().addSatellite(satellite);
            System.out.println("Добавлен спутник " + satellite.getName() + " в группировку " + constellationName);
        } else {
            System.out.println("Группировка не найдена: " + constellationName);
        }
    }

    /**
     * Выполняет миссии всех спутников в указанной группировке.
     */
    public void executeConstellationMission(String constellationName) {
        Optional<SatelliteConstellation> opt = constellationRepository.findByName(constellationName);
        if (opt.isPresent()) {
            System.out.println("=== ВЫПОЛНЕНИЕ МИССИЙ ДЛЯ ГРУППИРОВКИ: " + constellationName + " ===");
            opt.get().executeAllMissions();
        } else {
            System.out.println("Группировка не найдена: " + constellationName);
        }
    }

    /**
     * Активирует все спутники в группировке.
     */
    public void activateAllSatellites(String constellationName) {
        Optional<SatelliteConstellation> opt = constellationRepository.findByName(constellationName);
        if (opt.isPresent()) {
            System.out.println("=== АКТИВАЦИЯ СПУТНИКОВ В ГРУППИРОВКЕ: " + constellationName + " ===");
            for (Satellite satellite : opt.get().getSatellites()) {
                satellite.activate();
            }
        } else {
            System.out.println("Группировка не найдена: " + constellationName);
        }
    }

    /**
     * Выводит статус всех спутников в группировке.
     */
    public void showConstellationStatus(String constellationName) {
        Optional<SatelliteConstellation> opt = constellationRepository.findByName(constellationName);
        if (opt.isPresent()) {
            SatelliteConstellation c = opt.get();
            System.out.println("=== СТАТУС ГРУППИРОВКИ: " + constellationName + " ===");
            System.out.println("Количество спутников: " + c.getSatellites().size());
            for (Satellite satellite : c.getSatellites()) {
                System.out.println(satellite.getState());
            }
        } else {
            System.out.println("Группировка не найдена: " + constellationName);
        }
    }

    /**
     * Возвращает все группировки из репозитория.
     */
    public Map<String, SatelliteConstellation> getAllConstellations() {
        return constellationRepository.findAll();
    }
}
