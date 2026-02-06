package com.hbk.theatreservice.service;

import com.hbk.corefw.dto.Error;
import com.hbk.corefw.service.CoreService;
import com.hbk.theatreservice.dto.SeatDTO;
import com.hbk.theatreservice.dto.SeatGroupDTO;
import com.hbk.theatreservice.jdo.SeatGroupJDO;
import com.hbk.theatreservice.jdo.SeatJDO;
import com.hbk.theatreservice.repository.SeatGroupRepository;
import com.hbk.theatreservice.repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class SeatGroupService extends CoreService<SeatGroupDTO, SeatGroupJDO, Long, SeatGroupRepository> {

    @Autowired
    SeatRepository repository;

    @Override
    public void mapToDTO(SeatGroupJDO jdo, SeatGroupDTO dto) {

}

    @Override
    public void mapToJDO(SeatGroupDTO dto, SeatGroupJDO jdo) {
        List<SeatJDO> newSeatJDOS = new ArrayList<>();
        List<SeatJDO> finalList= new ArrayList<>();
        if(dto.getSeats() != null) {
            Set<Long> seatIds = new HashSet<>();
            for(SeatDTO seatDTO : dto.getSeats()){
                if(seatDTO.getId() != null){
                    seatIds.add(seatDTO.getId());
                } else {
                    List<SeatJDO> seatJDOs = repository.findByRowNoAndSeatNo(seatDTO.getRowNo(), seatDTO.getSeatNo());
                    if(!seatJDOs.isEmpty())
                        finalList.add(seatJDOs.get(0));
                    else {
                        SeatJDO seatJDO = new SeatJDO();
                        seatJDO.setSeatNo(seatDTO.getSeatNo());
                        seatJDO.setRowNo(seatDTO.getRowNo());
                        newSeatJDOS.add(seatJDO);
                    }
                }

            }
            if(!newSeatJDOS.isEmpty()){
                repository.saveAll(newSeatJDOS);
                finalList.addAll(newSeatJDOS);
            }
            if(!seatIds.isEmpty()){
                List<SeatJDO> seatJDOS1 = repository.findAllById(seatIds);
                finalList.addAll(seatJDOS1);
            }
            jdo.setSeats(finalList);
        }
    }

    @Override
    public List<Error> validateDTO(SeatGroupDTO dto) {
        return List.of();
    }
}
