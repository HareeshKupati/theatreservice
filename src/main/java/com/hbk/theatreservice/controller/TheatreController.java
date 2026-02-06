package com.hbk.theatreservice.controller;

import com.hbk.corefw.controller.SimpleCrudController;
import com.hbk.theatreservice.dto.TheatreDTO;
import com.hbk.theatreservice.jdo.TheatreJDO;
import com.hbk.theatreservice.repository.TheatreRepository;
import com.hbk.theatreservice.service.TheatreService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/theatres")
public class TheatreController extends SimpleCrudController<TheatreDTO, TheatreJDO, Long, TheatreRepository, TheatreService> {
}
