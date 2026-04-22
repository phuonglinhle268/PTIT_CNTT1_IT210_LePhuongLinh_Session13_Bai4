package org.example.java_web_session13_bai4.repository;

import org.hibernate.Session;

import java.time.LocalDate;

public class MedicineRepositoryImpl {
    @Override
    public List<Medicine> findExpiredMedicines(LocalDate today) {

        Session session = sessionFactory.getCurrentSession();

        String hql = "FROM Medicine m WHERE m.expiryDate < :today";

        return session.createQuery(hql, Medicine.class)
                .setParameter("today", today)
                .getResultList();
    }
}


//SO SÁNH
//HQL  => ít phụ thuộc vào db -> an toàn & dễ bảo trì hơn
//Làm việc với: entity (class Java)
//Ít phụ thuộc vào db
//Không ảnh hưởng khi muốn đổi tên cột (nếu không đổi field)
//Không tối ưu

//Native Query
//Làm việc với bảng và cột db
//Dễ lỗi toàn hệ thống khi muốn đổi tên cột
//Tính tổi ưu: linh hoạt