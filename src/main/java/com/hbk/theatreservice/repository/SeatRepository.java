package com.hbk.theatreservice.repository;

import com.hbk.corefw.repository.CoreRepository;
import com.hbk.theatreservice.jdo.SeatJDO;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeatRepository extends CoreRepository<SeatJDO, Long> {

    @Query("select seat from SeatJDO seat where rowNo= :rowNo and seatNo= :seatNo")
    List<SeatJDO> findByRowNoAndSeatNo(@Param("rowNo") String rowNo, @Param("seatNo") Integer seatNo);
}
