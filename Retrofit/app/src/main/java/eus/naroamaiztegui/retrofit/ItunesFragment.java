package eus.naroamaiztegui.retrofit;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SearchView;

import com.bumptech.glide.Glide;

import java.util.List;

import eus.naroamaiztegui.retrofit.databinding.FragmentItunesBinding;
import eus.naroamaiztegui.retrofit.databinding.ViewholderContentBinding;

public class ItunesFragment extends Fragment {

    private FragmentItunesBinding binding;




    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        //  1. INFLAR (CREAR) LA VISTA DEL FRAGMENTO
        // Esto convierte el archivo XML (fragment_itunes.xml) en objetos Java
        // 'binding' es una referencia a todos los elementos de la pantalla
        binding= FragmentItunesBinding.inflate(inflater, container, false);
        return binding.getRoot();




    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        //  . CONFIGURAR EL RECYCLER VIEW (LISTA DE RESULTADOS)
        ContentsAdapter contentsAdapter = new ContentsAdapter();
        binding.recyclerviewContents.setAdapter(contentsAdapter);

        //  2. CREAR EL VIEWMODEL (EL "CEREBRO" DEL FRAGMENTO)
        // El ViewModel maneja la lógica de negocio (API, datos)
        // Sobrevive cuando rotas el teléfono (no se pierden los datos)
        ItunesViewModel itunesViewModel = new ViewModelProvider(this).get(ItunesViewModel.class);

        //  3. CONFIGURAR EL BUSCADOR (SearchView)
        // 'binding.texto' es el campo de búsqueda en la pantalla
        binding.texto.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            // Esto se ejecuta cuando el usuario PRESIONA ENTER/SEARCH
            public boolean onQueryTextSubmit(String s) { return false; /*No hacemos nada especial al presionar enter */}

            @Override
            // Esto se ejecuta CADA VEZ que el usuario ESCRIBE ALGO
            // 's' es el texto que está escribiendo
            public boolean onQueryTextChange(String s) {
                //  Le decimos al ViewModel: "¡Busca esto en iTunes!"
                itunesViewModel.search(s);
                return false;
            }
        });
        //  4. OBSERVAR LOS RESULTADOS DE LA BÚSQUEDA
        // Cuando el ViewModel publica nuevos datos, aquí nos enteramos
        // crea un observador que "escucha" los cambios en los datos del ViewModel
        //getViewLifecycleOwner se asegura de que el observador esté vinculado al ciclo de vida del fragmento
        // hace que el observador solo esté activo cuando el fragmento esté en un estado adecuado (por ejemplo, visible para el usuario)
        itunesViewModel.responseMutableLiveData.observe(getViewLifecycleOwner(), new Observer<Itunes.Response>() {
            @Override
            // Esto se ejecuta cuando llegan nuevos datos del ViewModel
            public void onChanged(Itunes.Response response) {
                // to control the null pointer on results

                if(response != null && response.results !=null){
                    for(Itunes.Content content: response.results){
                        contentsAdapter.establishContentList(response.results);
                        Log.d("ApiReply",content.artistName +" "+ content.trackName+" "+ content.artworkUrl100);

                    }
                } else {
                    Log.d("ApiReplay", "No results found");
                }
            }


        });


    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    static class ContentViewHolder extends RecyclerView.ViewHolder {
        ViewholderContentBinding binding;

        public ContentViewHolder (@NonNull ViewholderContentBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }

    //Adapter class for the RecyclerView
    class ContentsAdapter extends RecyclerView.Adapter<ContentViewHolder>{
        List<Itunes.Content> contentList;

        @NonNull
        @Override
        public ContentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new ContentViewHolder(ViewholderContentBinding.inflate(getLayoutInflater(), parent, false));
        }

        @Override
        public void onBindViewHolder(@NonNull ContentViewHolder holder, int position) {
            Itunes.Content content = contentList.get(position);

            holder.binding.title.setText(content.trackName);
            holder.binding.artist.setText(content.artistName);
            Glide.with(requireActivity()).load(content.artworkUrl100).into(holder.binding.artwork);
        }

        @Override
        public int getItemCount() {
            return contentList == null ? 0 : contentList.size();
        }

        void establishContentList(List<Itunes.Content> contentList){
            this.contentList = contentList;
            notifyDataSetChanged();
        }
    }
}