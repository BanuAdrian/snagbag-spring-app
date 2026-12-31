package com.snagbag.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "surprise_bag")
public class SurpriseBag {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "store_id", nullable = false)
    private PartnerStore store;

    @NotNull
    @Positive
    @Column(name = "original_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal originalPrice;

    @NotNull
    @Positive
    @Column(name = "discounted_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal discountedPrice;

    @Min(0)
    @Column(nullable = false)
    private int stock;

    @NotNull
    @Column(name = "pickup_start", nullable = false)
    private LocalDateTime pickupStart;

    @NotNull
    @Column(name = "pickup_end", nullable = false)
    private LocalDateTime pickupEnd;

    @OneToMany(mappedBy = "bag")
    @JsonIgnore
    private List<Reservation> reservations = new ArrayList<>();

    public SurpriseBag() {

    }

    public SurpriseBag(Long id, PartnerStore store, BigDecimal originalPrice, BigDecimal discountedPrice, int stock, LocalDateTime pickupStart, LocalDateTime pickupEnd) {
        this.id = id;
        this.store = store;
        this.originalPrice = originalPrice;
        this.discountedPrice = discountedPrice;
        this.stock = stock;
        this.pickupStart = pickupStart;
        this.pickupEnd = pickupEnd;
    }

    public BigDecimal getOriginalPrice() {
        return originalPrice;
    }

    public void setOriginalPrice(BigDecimal originalPrice) {
        this.originalPrice = originalPrice;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public PartnerStore getStore() {
        return store;
    }

    public void setStore(PartnerStore store) {
        this.store = store;
    }

    public BigDecimal getDiscountedPrice() {
        return discountedPrice;
    }

    public void setDiscountedPrice(BigDecimal discountedPrice) {
        this.discountedPrice = discountedPrice;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public LocalDateTime getPickupStart() {
        return pickupStart;
    }

    public void setPickupStart( LocalDateTime pickupStart) {
        this.pickupStart = pickupStart;
    }

    public LocalDateTime getPickupEnd() {
        return pickupEnd;
    }

    public void setPickupEnd(LocalDateTime pickupEnd) {
        this.pickupEnd = pickupEnd;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }
}
