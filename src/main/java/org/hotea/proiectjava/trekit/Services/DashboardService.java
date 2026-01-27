package org.hotea.proiectjava.trekit.Services;

import org.hotea.proiectjava.trekit.Repository.DashboardRepository;

/**
 * Service pentru operatiile dashboard.
 * Se ocupa cu logica de business pentru operatiile aferente unui admin.
 */
public class DashboardService {
    private final DashboardRepository dashboardRepository;
    public DashboardService(DashboardRepository dashboardRepository)
    {
        this.dashboardRepository=dashboardRepository;
    }

    /**
     * Returneaza numarul total de useri logati
     * @return numar total useri
     */
    public int getUsersCount(){
        return dashboardRepository.getUsersCount();
    }

    /**
     * Returneaza numar total de drumetii
     * @return numar total drumetii
     */
    public int getTotalHikesCount(){
        return dashboardRepository.getTotalHikesCount();
    }

    /**
     * Returneaza  numar total de trasee
     * @return numar total trasee
     */
    public int getTotalTrailsCount(){
        return dashboardRepository.getTotalTrails();
    }
}
