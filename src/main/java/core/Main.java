package core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Main {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(Main.class, args);

        ConstellationRepository constellationRepository = context.getBean(ConstellationRepository.class);
        SpaceOperationCenterService operationCenter = context.getBean(SpaceOperationCenterService.class);

        System.out.println("ЗАПУСК СИСТЕМЫ УПРАВЛЕНИЯ СПУТНИКОВОЙ ГРУППИРОВКОЙ");
        System.out.println("============================================================");
        System.out.println();

        // Создание доменных объектов спутников (вне сервиса)
        System.out.println("СОЗДАНИЕ СПЕЦИАЛИЗИРОВАННЫХ СПУТНИКОВ:");
        System.out.println("---------------------------------------------");
        CommunicationSatellite commSat1 = new CommunicationSatellite("Связь-1", 0.85, 500);
        CommunicationSatellite commSat2 = new CommunicationSatellite("Связь-2", 0.75, 1000);
        ImagingSatellite imgSat1 = new ImagingSatellite("ДЗЗ-1", 0.92, 2.5);
        ImagingSatellite imgSat2 = new ImagingSatellite("ДЗЗ-2", 0.45, 1.0);
        ImagingSatellite imgSat3 = new ImagingSatellite("ДЗЗ-3", 0.15, 0.5);
        System.out.println("---------------------------------------------");

        // Создание группировок через сервис
        operationCenter.createAndSaveConstellation("Орбита-1");
        operationCenter.createAndSaveConstellation("Орбита-2");
        System.out.println("---------------------------------------------");
        System.out.println();

        // Добавление спутников в группировки через сервис
        System.out.println("📡 ДОБАВЛЕНИЕ СПУТНИКОВ:");
        operationCenter.addSatelliteToConstellation("Орбита-1", commSat1);
        operationCenter.addSatelliteToConstellation("Орбита-1", imgSat1);
        operationCenter.addSatelliteToConstellation("Орбита-1", imgSat2);
        operationCenter.addSatelliteToConstellation("Орбита-2", commSat2);
        operationCenter.addSatelliteToConstellation("Орбита-2", imgSat3);
        System.out.println("-----------------------------------");
        System.out.println();

        // Активация спутников в группировке Орбита-1
        operationCenter.activateAllSatellites("Орбита-1");
        System.out.println();

        // Выполнение миссий для группировки Орбита-1
        operationCenter.executeConstellationMission("Орбита-1");
        System.out.println();

        // Просмотр статуса группировки Орбита-1
        operationCenter.showConstellationStatus("Орбита-1");
        System.out.println();

        // Вывод всего содержимого репозитория
        System.out.println(operationCenter.getAllConstellations());

        context.close();
    }
}
