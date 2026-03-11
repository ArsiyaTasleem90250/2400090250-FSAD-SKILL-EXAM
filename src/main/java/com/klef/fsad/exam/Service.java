package com.klef.fsad.exam;

import java.util.Date;
import javax.persistence.*;

@Entity
@Table(name="service")
public class Service 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @Temporal(TemporalType.DATE)
    private Date date;

    private String status;

    public Service()
    {
        
    }

    public Service(String name, Date date, String status)
    {
        this.name = name;
        this.date = date;
        this.status = status;
    }

    public int getId() 
    {
        return id;
    }

    public String getName() 
    {
        return name;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public Date getDate() 
    {
        return date;
    }

    public void setDate(Date date) 
    {
        this.date = date;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }
}