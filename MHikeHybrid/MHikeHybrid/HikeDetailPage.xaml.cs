using System;
using Microsoft.Maui.Controls;
using MHikeHybrid.Data;
using MHikeHybrid.Models;

namespace MHikeHybrid;

public partial class HikeDetailPage : ContentPage
{
    private readonly bool _isEdit;
    private readonly Hike _hike;

    public HikeDetailPage(Hike hike = null)
    {
        InitializeComponent();

        if (hike == null)
        {
            _isEdit = false;
            _hike = new Hike();
            Title = "Add hike";
        }
        else
        {
            _isEdit = true;
            _hike = new Hike
            {
                Id = hike.Id,
                Name = hike.Name,
                Location = hike.Location,
                Date = hike.Date,
                LengthKm = hike.LengthKm,
                Difficulty = hike.Difficulty,
                Description = hike.Description
            };
            Title = "Edit hike";
            DeleteButton.IsVisible = true;
        }

        NameEntry.Text = _hike.Name;
        LocationEntry.Text = _hike.Location;
        DatePicker.Date = _hike.Date;
        LengthEntry.Text = _hike.LengthKm == 0 ? "" : _hike.LengthKm.ToString();
        DifficultyPicker.SelectedItem = _hike.Difficulty;
        DescriptionEditor.Text = _hike.Description;
    }

    private async void OnSaveClicked(object sender, EventArgs e)
    {
        if (string.IsNullOrWhiteSpace(NameEntry.Text) ||
            string.IsNullOrWhiteSpace(LocationEntry.Text) ||
            string.IsNullOrWhiteSpace(LengthEntry.Text))
        {
            await DisplayAlert("Error",
                "Name, location and length are required.",
                "OK");
            return;
        }

        if (!double.TryParse(LengthEntry.Text, out double length) || length <= 0)
        {
            await DisplayAlert("Error",
                "Length must be a positive number.",
                "OK");
            return;
        }

        string difficulty = DifficultyPicker.SelectedItem as string ?? "Easy";

        _hike.Name = NameEntry.Text.Trim();
        _hike.Location = LocationEntry.Text.Trim();
        _hike.Date = DatePicker.Date;
        _hike.LengthKm = length;
        _hike.Difficulty = difficulty;
        _hike.Description = DescriptionEditor.Text ?? string.Empty;

        if (_isEdit)
            HikeRepository.Update(_hike);
        else
            HikeRepository.Add(_hike);

        await DisplayAlert("Saved", "Hike saved successfully.", "OK");
        await Navigation.PopAsync();
    }

    private async void OnDeleteClicked(object sender, EventArgs e)
    {
        bool confirm = await DisplayAlert(
            "Delete",
            $"Delete hike '{_hike.Name}'?",
            "Yes", "No");

        if (!confirm) return;

        HikeRepository.Delete(_hike.Id);
        await Navigation.PopAsync();
    }
}
