using System;
using Microsoft.Maui.Controls;

namespace MHikeHybrid;

public partial class MainPage : ContentPage
{
    public MainPage()
    {
        InitializeComponent();
    }

    private async void OnAddClicked(object sender, EventArgs e)
    {
        await Navigation.PushAsync(new HikeDetailPage());
    }

    private async void OnViewClicked(object sender, EventArgs e)
    {
        await Navigation.PushAsync(new HikeListPage());
    }
}
