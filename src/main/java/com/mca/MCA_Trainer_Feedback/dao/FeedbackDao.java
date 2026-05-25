package com.mca.MCA_Trainer_Feedback.dao;

import com.snpsu.MCA_Trainer_Feedback.model.Feedback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class FeedbackDao {
    @Autowired
    private JdbcTemplate jdbcTemplate;
    private static final String INSERT_FEEDBACK_SQL=
            "INSERT INTO feedback(topics,concepts,interaction,delivery,overall_rating,trainer_name,submitted_by)VALUES(?,?,?,?,?,?,?)";
    private static final String SELECT_ALL_FEEDBACK_SQL=
            "SELECT*FROM feedback";
    public int saveFeedback(Feedback feedback){
        return jdbcTemplate.update(INSERT_FEEDBACK_SQL,
                feedback.getTopics(),
                feedback.getConcepts(),
                feedback.getInteraction(),
                feedback.getDelivery(),
                feedback.getOverallRating(),
                feedback.getTrainerName(),
                feedback.getSubmittedBy());
    }
    public List<Feedback> getAllFeedback(){
        return jdbcTemplate.query(SELECT_ALL_FEEDBACK_SQL,
                new FeedbackRowMapper());
    }
    private static class FeedbackRowMapper implements RowMapper<Feedback>{
        @Override
        public Feedback mapRow(ResultSet rs,int rowNum)throws SQLException{
            Feedback feedback=new Feedback();
            feedback.setTopics(rs.getInt("topics"));
            feedback.setConcepts(rs.getInt("concepts"));
            feedback.setInteraction(rs.getInt("interaction"));
            feedback.setDelivery(rs.getInt("delivery"));
            feedback.setTrainerName(rs.getString("trainer_name"));
            feedback.setSubmittedBy(rs.getString("submitted_by"));
            return feedback;
        }
    }
}