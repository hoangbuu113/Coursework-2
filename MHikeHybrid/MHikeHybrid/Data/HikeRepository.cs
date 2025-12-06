using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text.Json;
using Microsoft.Maui.Storage;
using MHikeHybrid.Models;

namespace MHikeHybrid.Data;

public static class HikeRepository
{
    private static readonly string FilePath =
        Path.Combine(FileSystem.AppDataDirectory, "hikes.json");

    private static List<Hike> _hikes = new List<Hike>();
    private static bool _loaded = false;

    private static void Load()
    {
        if (_loaded) return;

        try
        {
            if (File.Exists(FilePath))
            {
                string json = File.ReadAllText(FilePath);
                if (!string.IsNullOrWhiteSpace(json))
                {
                    var data = JsonSerializer.Deserialize<List<Hike>>(json);
                    if (data != null)
                        _hikes = data;
                }
            }
        }
        catch
        {
            _hikes = new List<Hike>();
        }

        _loaded = true;
    }

    private static void Save()
    {
        try
        {
            var json = JsonSerializer.Serialize(_hikes);
            Directory.CreateDirectory(Path.GetDirectoryName(FilePath)!);
            File.WriteAllText(FilePath, json);
        }
        catch
        {
            // nếu lỗi ghi file thì tạm bỏ qua, để app không crash
        }
    }

    public static List<Hike> GetAll()
    {
        Load();
        return _hikes
            .OrderByDescending(h => h.Date)
            .ToList();
    }

    public static void Add(Hike hike)
    {
        Load();

        int nextId = _hikes.Count == 0 ? 1 : _hikes.Max(h => h.Id) + 1;
        hike.Id = nextId;

        _hikes.Add(hike);
        Save();
    }

    public static void Update(Hike hike)
    {
        Load();

        var existing = _hikes.FirstOrDefault(h => h.Id == hike.Id);
        if (existing != null)
        {
            existing.Name = hike.Name;
            existing.Location = hike.Location;
            existing.Date = hike.Date;
            existing.LengthKm = hike.LengthKm;
            existing.Difficulty = hike.Difficulty;
            existing.Description = hike.Description;

            Save();
        }
    }

    public static void Delete(int id)
    {
        Load();

        var existing = _hikes.FirstOrDefault(h => h.Id == id);
        if (existing != null)
        {
            _hikes.Remove(existing);
            Save();
        }
    }
}
