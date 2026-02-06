package com.hbk.theatreservice.repository;

import com.hbk.corefw.repository.CoreRepository;
import com.hbk.theatreservice.jdo.TheatreJDO;
import org.springframework.stereotype.Repository;

@Repository
public interface TheatreRepository extends CoreRepository<TheatreJDO, Long> {
}
