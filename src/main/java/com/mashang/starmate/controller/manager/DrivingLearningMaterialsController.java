
package com.mashang.starmate.controller.manager;

import com.mashang.starmate.service.manager.IDrivingLearningMaterialsService;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;

import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.RequestMapping;

import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.RestController;

@Slf4j

@RestController

@RequestMapping("/drivingLearningMaterials")

public class DrivingLearningMaterialsController {

    @Autowired

    private IDrivingLearningMaterialsService drivingLearningMaterialsService;

}
