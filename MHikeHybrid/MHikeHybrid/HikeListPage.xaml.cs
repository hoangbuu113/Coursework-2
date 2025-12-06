using System;
using System.Collections.ObjectModel;
using Microsoft.Maui.Controls;
using MHikeHybrid.Data;
using MHikeHybrid.Models;

namespace MHikeHybrid;

public partial class HikeListPage : ContentPage
{
    public ObservableCollection<Hike> Hikes { get; } =
        new ObservableCollection<Hike>();

    public HikeListPage()
    {
        InitializeComponent();
        BindingContext = this;
    }

    protected override void OnAppearing()
    {
        base.OnAppearing();

        Hikes.Clear();
        foreach (var h in HikeRepository.GetAll())
        {
            Hikes.Add(h);
        }

        HikeCollection.ItemsSource = Hikes;
    }

    private async void OnAddClicked(object sender, EventArgs e)
    {
        await Navigation.PushAsync(new HikeDetailPage());
    }

    private async void OnSelectionChanged(object sender, SelectionChangedEventArgs e)
    {
        if (e.CurrentSelection == null || e.CurrentSelection.Count == 0)
            return;

        var selected = e.CurrentSelection[0] as Hike;
        if (selected == null) return;

        await Navigation.PushAsync(new HikeDetailPage(selected));

        ((CollectionView)sender).SelectedItem = null;
    }
}
