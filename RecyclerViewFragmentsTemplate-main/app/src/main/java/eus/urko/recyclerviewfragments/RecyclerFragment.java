package eus.urko.recyclerviewfragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RatingBar;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import eus.urko.recyclerviewfragments.databinding.FragmentRecyclerBinding;
import eus.urko.recyclerviewfragments.databinding.ViewholderElementBinding;

public class RecyclerFragment extends Fragment {


    // Binding generado para acceder a las vistas del layout del fragment
    private FragmentRecyclerBinding binding;
    // ViewModel que contiene la lista de Element y permite observar cambios
    private ElementsViewModel elementsViewModel;
    // Controlador de navegación para movernos a otros fragments
    private NavController navController;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return (binding = FragmentRecyclerBinding.inflate(inflater, container, false)).getRoot();
    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        elementsViewModel = new ViewModelProvider(requireActivity()).get(ElementsViewModel.class);
        navController = Navigation.findNavController(view);
// Obtener el ViewModel compartido con la Activity (para persistir datos entre fragments)
        elementsViewModel = new ViewModelProvider(requireActivity()).get(ElementsViewModel.class);
        // Inicializar NavController usando la vista del fragment
        navController = Navigation.findNavController(view);

        // Botón flotante: al pulsar, navegamos al fragment para crear un nuevo elemento
        binding.floatingActionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navController.navigate(R.id.action_recyclerFragment_to_newElementFragment);
            }
        });

        // Crear el adapter y asignarlo al RecyclerView
        ElementsAdapter elementsAdapter = new ElementsAdapter();
        binding.listaRecyclerView.setAdapter(elementsAdapter);

        // Añadir separación/divisor vertical entre items
        binding.listaRecyclerView.addItemDecoration(new DividerItemDecoration(requireContext(), DividerItemDecoration.VERTICAL));

        // Observar la LiveData del ViewModel; cuando la lista cambie, actualizar el adapter
        elementsViewModel.get().observe(getViewLifecycleOwner(), new Observer<List<Element>>() {
            @Override
            public void onChanged(List<Element> elements) {
                elementsAdapter.establishList(elements);// pasar la lista al adapter y refrescar
            }
        });
    }


    /*
      Adapter para el RecyclerView. Gestiona la creación/enlazado de ViewHolders y la lista de Element.
    */
    class ElementsAdapter extends RecyclerView.Adapter<ElementViewHolder> {

        // Lista actual de elementos; puede ser null hasta que el ViewModel la proporcione
        List<Element> elements;

        @NonNull
        @Override
        public ElementViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            // Inflar el layout del viewholder usando View Binding específico para el item
            return new ElementViewHolder(ViewholderElementBinding.inflate(getLayoutInflater(), parent, false));
        }

        @Override
        public void onBindViewHolder(@NonNull ElementViewHolder holder, int position) {
            // Recuperar el elemento correspondiente y asignar sus datos a las vistas
            Element element = elements.get(position);

            holder.binding.name.setText(element.name);           // asignar nombre
            holder.binding.ratingBar.setRating(element.rating);  // asignar valoración
            holder.binding.imageView.setImageResource(element.image); // asignar imagen por recurso
        }

        @Override
        public int getItemCount() {
            // Devolver el tamaño de la lista o 0 si aún no existe
            return elements != null ? elements.size() : 0;
        }

        // Método para establecer/actualizar la lista desde fuera (p. ej. Observer)
        public void establishList(List<Element> elements){
            this.elements = elements;
            notifyDataSetChanged(); // notificar al RecyclerView que los datos cambiaron
        }
    }

    /*
      ViewHolder que contiene el binding del layout del item.
      Mantener el binding como campo facilita acceder a las vistas del item.
    */
    static class ElementViewHolder extends RecyclerView.ViewHolder {
        private final ViewholderElementBinding binding;

        public ElementViewHolder(ViewholderElementBinding binding) {
            super(binding.getRoot()); // pasar la vista raíz al constructor padre
            this.binding = binding;   // guardar el binding para usar en onBindViewHolder
        }
    }
}