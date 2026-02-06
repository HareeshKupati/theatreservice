package com.hbk.theatreservice.service;

import com.hbk.corefw.dto.Error;
import com.hbk.corefw.service.CoreService;
import com.hbk.theatreservice.dto.SeatDTO;
import com.hbk.theatreservice.dto.SeatGroupDTO;
import com.hbk.theatreservice.dto.TheatreDTO;
import com.hbk.theatreservice.jdo.SeatGroupJDO;
import com.hbk.theatreservice.jdo.SeatJDO;
import com.hbk.theatreservice.jdo.TheatreJDO;
import com.hbk.theatreservice.repository.SeatGroupRepository;
import com.hbk.theatreservice.repository.TheatreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class TheatreService extends CoreService<TheatreDTO, TheatreJDO, Long, TheatreRepository> {
    @Autowired
    SeatGroupRepository seatGroupRepository;

    @Override
    public void mapToDTO(TheatreJDO jdo, TheatreDTO dto) {

    }

    @Override
    public void mapToJDO(TheatreDTO dto, TheatreJDO jdo) {
        if (!CollectionUtils.isEmpty(dto.getSeatGroupIds())) {
            List<SeatGroupJDO> seatGroupJDOS = seatGroupRepository.findAllById(dto.getSeatGroupIds());
            jdo.setSeatGroups(seatGroupJDOS);
        }
    }

    @Override
    public List<Error> validateDTO(TheatreDTO dto) {
        return List.of();
    }
}
