package com.hbk.theatreservice.jdo;

import com.hbk.corefw.jdo.CoreIdJDO;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "seat")
public class SeatJDO extends CoreIdJDO {
    @Column(name = "row_no", nullable = false)
    private String rowNo;

    @Column(name = "seat_no", nullable = false)
    private Integer seatNo;

    public String getRowNo() {
        return rowNo;
    }

    public void setRowNo(String rowNo) {
        this.rowNo = rowNo;
    }

    public Integer getSeatNo() {
        return seatNo;
    }

    public void setSeatNo(Integer seatNo) {
        this.seatNo = seatNo;
    }

}
