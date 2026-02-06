package com.hbk.theatreservice.jdo;

import com.hbk.corefw.jdo.CoreIdJDO;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "theatre")
public class TheatreJDO extends CoreIdJDO {
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String address;
    @Column(nullable = false)
    private String city;
    @Column(nullable = false)
    private String state;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name = "theatre_seatgroup", joinColumns = @JoinColumn(name = "theatre_id"), inverseJoinColumns = @JoinColumn(name = "seatgroup_id"))
    private List<SeatGroupJDO> seatGroups;

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<SeatGroupJDO> getSeatGroups() {
        return seatGroups;
    }

    public void setSeatGroups(List<SeatGroupJDO> seatGroups) {
        this.seatGroups = seatGroups;
    }
}
