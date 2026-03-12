package com.nwu.mapper;

import com.nwu.pojo.Emp;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface EmpMapper {
    //查询全部员工数据的数量
    //@Select("select count(*) from emp")
    public Long count(@Param("name") String name,
                      @Param("gender") Short gender,
                      @Param("begin") LocalDate begin,
                      @Param("end") LocalDate end);

    //查询全部员工数据
    //@Select("select * from emp limit #{start}, #{pageSize} ")
    public List<Emp> list(
                          @Param("start") Integer start,
                          @Param("pageSize") Integer pageSize,
                          @Param("name") String name,
                          @Param("gender") Short gender,
                          @Param("begin") LocalDate begin,
                          @Param("end") LocalDate end
                          );

    public void delete(Integer[] ids);

    @Insert("insert into emp (username, " +
            "name, gender, image, " +
            "job, entrydate, dept_id, " +
            "create_time, update_time) " +
            "values (#{username},#{name},#{gender},#{image},#{job},#{entrydate}" +
            ",#{deptId},#{createTime},#{updateTime})")
    public void add(Emp emp);

    @Select("select * from emp where id=#{id}")
   public  Emp getById(Integer id);

   // @Update("update emp set username=#{username},name=#{name},image=#{image},gender=#{gender},job=#{job}," +
    //        "entrydate=#{entrydate},dept_id=#{deptId},update_time=#{updateTime}" +
   //         "where id=#{id}")
    //因为这个地方要用动态sql
   public void update(Emp emp);

   //根据用户名和密码来查询员工
    @Select("select * from emp where username=#{username} and password=#{password}")
    public Emp login(Emp emp);
}
