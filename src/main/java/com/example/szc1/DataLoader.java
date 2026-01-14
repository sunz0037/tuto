package com.example.szc1;

import com.example.szc1.entity.*;
import com.example.szc1.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataLoader.class);

    @Autowired
    private WechatUserRepository wechatUserRepository;

    @Autowired
    private StudentRecruitRepository studentRecruitRepository;

    @Autowired
    private TeacherRecruitRepository teacherRecruitRepository;

    @Override
    public void run(String... args) throws Exception {
        // 检查是否已有数据，如果有则跳过
        if (wechatUserRepository.count() > 0) {
            logger.info("Database already has data, skipping test data insertion");
            return;
        }

        logger.info("Starting test data insertion...");

        // 1. 插入微信用户数据
        WechatUser wxUser1 = new WechatUser();
        wxUser1.setOpenid("openid_001");
        wxUser1.setNickname("小明");
        wxUser1.setGender(1);
        wxUser1.setCity("北京");
        wxUser1.setProvince("北京");
        wxUser1.setCountry("中国");
        wxUser1.setAvatarUrl("https://example.com/avatar1.jpg");

        WechatUser wxUser2 = new WechatUser();
        wxUser2.setOpenid("openid_002");
        wxUser2.setNickname("小红");
        wxUser2.setGender(2);
        wxUser2.setCity("上海");
        wxUser2.setProvince("上海");
        wxUser2.setCountry("中国");
        wxUser2.setAvatarUrl("https://example.com/avatar2.jpg");

        wechatUserRepository.saveAll(List.of(wxUser1, wxUser2));
        logger.info("WeChat user data insertion completed");

        // 2. 插入学生招聘数据（寻找学生的信息）
        StudentRecruit sr1 = new StudentRecruit();
        sr1.setWechatUser(wxUser1);
        sr1.setTeacherGender("男");
        sr1.setGoodSubjects("数学、物理");
        sr1.setTeacherEducation("硕士");
        sr1.setTeachingFormat("一对一辅导");
        sr1.setTeachingTime("周末上午9:00-12:00");
        sr1.setTeachingArea("北京市海淀区");
        sr1.setSalaryRange("300-500元/小时");
        sr1.setPaymentMethod("按小时结算");
        sr1.setIntroduction("我是一名数学硕士，有3年辅导经验，擅长帮助学生提高数学成绩。");
        sr1.setContactName("王老师");
        sr1.setContactPhone("13800138001");
        sr1.setContactWechat("teacher_wang");
        sr1.setTeacherSchool("清华大学");
        sr1.setTeacherMajor("应用数学");
        sr1.setStatus(1);
        sr1.setCreatedAt(LocalDateTime.now());
        sr1.setUpdatedAt(LocalDateTime.now());

        StudentRecruit sr2 = new StudentRecruit();
        sr2.setWechatUser(wxUser2);
        sr2.setTeacherGender("女");
        sr2.setGoodSubjects("英语、语文");
        sr2.setTeacherEducation("本科");
        sr2.setTeachingFormat("小班辅导（3-5人）");
        sr2.setTeachingTime("周一至周五晚上19:00-21:00");
        sr2.setTeachingArea("上海市浦东新区");
        sr2.setSalaryRange("200-300元/小时");
        sr2.setPaymentMethod("按周结算");
        sr2.setIntroduction("我是一名英语专业毕业生，有2年教学经验，擅长英语听说读写全面提升。");
        sr2.setContactName("李老师");
        sr2.setContactPhone("13900139002");
        sr2.setContactWechat("teacher_li");
        sr2.setTeacherSchool("上海交通大学");
        sr2.setTeacherMajor("英语语言文学");
        sr2.setStatus(1);
        sr2.setCreatedAt(LocalDateTime.now());
        sr2.setUpdatedAt(LocalDateTime.now());

        studentRecruitRepository.saveAll(List.of(sr1, sr2));
        logger.info("Student recruit data insertion completed");

        // 3. 插入教师招聘数据（寻找教师的信息）
        TeacherRecruit tr1 = new TeacherRecruit();
        tr1.setWechatUser(wxUser1);
        tr1.setSubject("数学");
        tr1.setStudentTarget("高中一年级学生");
        tr1.setLearningGoal("提高数学成绩，备战期末考试");
        tr1.setTeacherEducation("本科及以上");
        tr1.setTeachingFormat("一对一辅导");
        tr1.setTeachingTime("每周一、三、五晚上18:30-20:30");
        tr1.setTeachingLocation("北京市朝阳区");
        tr1.setSalaryRange("250-400元/小时");
        tr1.setPaymentMethod("按月结算");
        tr1.setContactName("张女士");
        tr1.setContactPhone("13700137001");
        tr1.setContactWechat("parent_zhang");
        tr1.setTeacherMajor("数学相关专业");
        tr1.setTeacherGender("不限");
        tr1.setStatus(1);
        tr1.setCreatedAt(LocalDateTime.now());
        tr1.setUpdatedAt(LocalDateTime.now());

        TeacherRecruit tr2 = new TeacherRecruit();
        tr2.setWechatUser(wxUser2);
        tr2.setSubject("英语");
        tr2.setStudentTarget("初中三年级学生");
        tr2.setLearningGoal("提高英语听说能力，备战中考");
        tr2.setTeacherEducation("本科及以上");
        tr2.setTeachingFormat("一对一辅导");
        tr2.setTeachingTime("每周二、四、六上午10:00-12:00");
        tr2.setTeachingLocation("上海市徐汇区");
        tr2.setSalaryRange("200-350元/小时");
        tr2.setPaymentMethod("按次结算");
        tr2.setContactName("王先生");
        tr2.setContactPhone("13600136002");
        tr2.setContactWechat("parent_wang");
        tr2.setTeacherMajor("英语相关专业");
        tr2.setTeacherGender("不限");
        tr2.setStatus(1);
        tr2.setCreatedAt(LocalDateTime.now());
        tr2.setUpdatedAt(LocalDateTime.now());

        teacherRecruitRepository.saveAll(List.of(tr1, tr2));
        logger.info("Teacher recruit data insertion completed");

        logger.info("All test data insertion completed!");
    }
}