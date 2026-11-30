package com.example.mvvm_note.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.mvvm_note.R;
import com.example.mvvm_note.data.model.AirPollution;
import com.example.mvvm_note.data.model.AirPollutionItem;
import com.example.mvvm_note.data.model.Weather;
import com.example.mvvm_note.databinding.FragmentAvisSeanceBinding;
import com.example.mvvm_note.domain.AvisSeance;
import com.example.mvvm_note.viewmodel.MeteoViewModel;

import dagger.hilt.android.AndroidEntryPoint;

/**
 * Écran « Avis sur la séance » : indique si les séances sur terre et sur eau
 * peuvent être maintenues, à partir de la qualité de l'air et de la température.
 * La règle de décision vit dans {@link AvisSeance} (classe pure, testée sur la JVM) ;
 * ce fragment ne fait que l'afficher.
 */
@AndroidEntryPoint
public class AvisSeanceFragment extends Fragment {

    private FragmentAvisSeanceBinding binding;
    private MeteoViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentAvisSeanceBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(MeteoViewModel.class);

        // Le repository est un singleton : on lit ici les mêmes données que
        // l'écran d'accueil. On recalcule l'avis dès que l'une change.
        viewModel.getMeteo().observe(getViewLifecycleOwner(),
                meteo -> calculerEtAfficher());
        viewModel.getAir().observe(getViewLifecycleOwner(),
                air -> calculerEtAfficher());

        // Erreur : on affiche le message, ou on le masque (null)
        viewModel.getErreur().observe(getViewLifecycleOwner(), msg -> {
            binding.textErreur.setText(msg);
            binding.textErreur.setVisibility(
                    msg == null ? View.GONE : View.VISIBLE);
        });
    }

    private void calculerEtAfficher() {
        Weather meteo = viewModel.getMeteo().getValue();
        AirPollution air = viewModel.getAir().getValue();

        if (meteo == null || meteo.getMain() == null
                || air == null || air.getMesure() == null) {
            Toast.makeText(requireContext(), R.string.avis_pas_charge,
                    Toast.LENGTH_SHORT).show();
            return;
        }

        AirPollutionItem mesure = air.getMesure();
        int aqi = mesure.getMain().getAqi();
        double temperature = meteo.getMain().getTemperature();

        afficher(binding.textAvisTerre,
                AvisSeance.estMaintenue(AvisSeance.Type.TERRE, aqi, temperature));
        afficher(binding.textAvisEau,
                AvisSeance.estMaintenue(AvisSeance.Type.EAU, aqi, temperature));
    }

    /** Affiche « Maintenue » (vert) ou « Annulée » (rouge). */
    private void afficher(TextView vue, boolean maintenue) {
        vue.setText(maintenue ? R.string.maintenue : R.string.annulee);
        vue.setTextColor(ContextCompat.getColor(requireContext(),
                maintenue ? android.R.color.holo_green_dark
                          : android.R.color.holo_red_dark));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
