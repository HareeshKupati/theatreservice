package com.hbk.theatreservice.jdo;

import com.hbk.corefw.jdo.CoreIdJDO;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "seatgroup")
public class SeatGroupJDO extends CoreIdJDO {

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private BigDecimal price;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name = "seat_seatgroup", inverseJoinColumns = @JoinColumn(name = "seat_id"), joinColumns = @JoinColumn(name = "seatgroup_id"))
    private List<SeatJDO> seats;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public List<SeatJDO> getSeats() {
        return seats;
    }

    public void setSeats(List<SeatJDO> seats) {
        this.seats = seats;
    }
}
