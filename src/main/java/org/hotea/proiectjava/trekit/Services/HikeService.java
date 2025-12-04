package org.hotea.proiectjava.trekit.Services;

import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Repository.AuthRepository;
import org.hotea.proiectjava.trekit.Repository.HikeRepository;

public class HikeService {
    private final HikeRepository hikeRepository;
    private static HikeService instance;

    public HikeService(HikeRepository hikeRepository) {
        this.hikeRepository = hikeRepository;
    }

    public static HikeService getInstance() {
        if (instance == null) instance = new HikeService(new HikeRepository());
        return instance;
    }

    public void createHike(Hike hike) {
        hikeRepository.insertHike(hike);
    }
}
