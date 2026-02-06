package com.hbk.theatreservice.repository;

import com.hbk.corefw.repository.CoreRepository;
import com.hbk.theatreservice.jdo.SeatGroupJDO;
import org.springframework.stereotype.Repository;

@Repository
public interface SeatGroupRepository extends CoreRepository<SeatGroupJDO, Long> {

}
