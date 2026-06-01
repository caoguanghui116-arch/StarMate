package com.mashang.starmate.common.constant;

/**
 * 教练状态常量
 * <p>
 * 定义教练的任职状态编码。系统中教练只有两种状态：
 * <ul>
 *   <li><b>在职（ON_STATUS）：</b>教练正常工作中，可接收预约</li>
 *   <li><b>离职（OFF_STATUS）：</b>教练已离职，不再接收预约</li>
 * </ul>
 * 使用字符串"1"和"0"而非布尔值，便于后续扩展中间状态（如"休假"等）。
 * </p>
 *
 * @author StarMate
 */
public class InstructorConstants {

    /**
     * 在职状态（值为"1"）
     * <p>教练当前在职，可正常接收学员预约。</p>
     */
    public static final String ON_STATUS = "1";

    /**
     * 离职状态（值为"0"）
     * <p>教练已离职，不再参与排班和预约。</p>
     */
    public static final String OFF_STATUS = "0";
}
