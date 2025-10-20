package org.example.controller;


import org.example.dao.StepsDAO;
import org.example.model.Steps;
import org.example.model.StepsRequest;
import org.example.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/steps")
public class StepsController {

    @Autowired
    private final StepsDAO stepsDAO;

    public StepsController(StepsDAO stepsDAO) {
        this.stepsDAO = stepsDAO;
    }

    @PostMapping
    public void saveSteps(@RequestBody StepsRequest request) {
        User user = new User();
        user.setId(request.getUserId());

        Steps steps = new Steps(request.getDate(), request.getStepsCount(), user);
        stepsDAO.saveSteps(steps);
    }

    @PostMapping("/{update}")
    public void updateSteps(@RequestBody StepsRequest request) {
        User user = new User();
        user.setId(request.getUserId());

        Steps steps = new Steps(request.getDate(), request.getStepsCount(), user);
        stepsDAO.updateSteps(steps);
    }

    // Хз как сделать и надо ли?
//    @PostMapping("/{delete}")
//    public void deleteSteps(@RequestBody StepsRequest request) {
//        User user = new User();
//        user.setId(request.getUserId());
//
//        Steps steps = new Steps(request.getDate(), request.getStepsCount(), user);
//        stepsDAO.deleteSteps(steps);
//    }
}
