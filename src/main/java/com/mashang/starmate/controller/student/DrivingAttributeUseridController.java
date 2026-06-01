
package com.mashang.starmate.controller.student;

import com.mashang.starmate.service.student.IDrivingAttributeUseridService;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;

import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.RequestMapping;

import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.RestController;

@Slf4j

@RestController

@RequestMapping("/drivingAttributeUserid")

public class DrivingAttributeUseridController {

    @Autowired

    private IDrivingAttributeUseridService drivingAttributeUseridService;

}
