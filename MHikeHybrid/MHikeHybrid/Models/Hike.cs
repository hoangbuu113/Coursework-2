namespace MHikeHybrid.Models;

public class Hike
{
    public int Id { get; set; }
    public string Name { get; set; } = string.Empty;
    public string Location { get; set; } = string.Empty;
    public DateTime Date { get; set; } = DateTime.Today;
    public double LengthKm { get; set; } = 0;
    public string Difficulty { get; set; } = "Easy";
    public string Description { get; set; } = string.Empty;
}
