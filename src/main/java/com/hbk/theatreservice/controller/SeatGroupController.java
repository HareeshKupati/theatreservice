package com.hbk.theatreservice.controller;

import com.hbk.corefw.controller.SimpleCrudController;
import com.hbk.theatreservice.dto.SeatGroupDTO;
import com.hbk.theatreservice.jdo.SeatGroupJDO;
import com.hbk.theatreservice.repository.SeatGroupRepository;
import com.hbk.theatreservice.service.SeatGroupService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/seatgroups")
public class SeatGroupController extends SimpleCrudController<SeatGroupDTO, SeatGroupJDO,Long, SeatGroupRepository, SeatGroupService> {
}
