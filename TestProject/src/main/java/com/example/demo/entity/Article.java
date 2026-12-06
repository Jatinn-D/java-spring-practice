package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "bill_articles")
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String articleName;  // Individual article gross weight
    private String articlePhotoPath;
    private String descriptions; // e.g., "Broken, Bend"
    
    @Positive(message = "Net weight must be positive")
    private Double netWeight;

    @Positive(message = "Gross weight must be positive")
    private Double grossWeight;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bill_id")
    @JsonIgnore
    private Bill bill;

    // Getters and Setters...
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getArticleName() { return articleName; }
    public void setArticleName(String articleName) { this.articleName = articleName; }
    public Double getNetWeight() { return netWeight; }
    public void setNetWeight(Double netWeight) { this.netWeight = netWeight; }
    public Double getGrossWeight() { return grossWeight; }
    public void setGrossWeight(Double grossWeight) { this.grossWeight = grossWeight; }
    public String getArticlePhotoPath() { return articlePhotoPath; }
    public void setArticlePhotoPath(String articlePhotoPath) { this.articlePhotoPath = articlePhotoPath; }
    public String getDescriptions() { return descriptions; }
    public void setDescriptions(String descriptions) { this.descriptions = descriptions; }
    public Bill getBill() { return bill; }
    public void setBill(Bill bill) { this.bill = bill; }
}