
/**
 * Write a description of class OrderItem here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class OrderItem
{
    /**
     * 1. Эхний класс: OrderItem (Захиалгын нэг бараа)
    Энэ класс нь дэлгүүрийн нэг барааны мэдээллийг хадгална.

    Талбарууд (Fields):
    private String name; — Барааны нэр
    private String category; — Барааны ангилал (Жишээ нь: "Жимс", "Хүнс", "Ундаа")
    private double price; — Барааны үнэ

    Байгуулагч (Constructor):
    public OrderItem(String name, String category, double price) — Гурван
    талбарт анхны утгуудыг онооно.

    Методууд (Methods):
    public String getCategory() — Барааны ангиллыг буцаана.
    public double getPrice() — Барааны үнийг буцаана.
     */
    private String name;
    private String category;
    private double price;

    public OrderItem(String name, String category, double price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public String getCategory() { 
        return category; 
    }

    public double getPrice() { 
        return price; 
    }
}