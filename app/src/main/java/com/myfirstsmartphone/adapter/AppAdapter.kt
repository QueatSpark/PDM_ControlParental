package com.myfirstsmartphone.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.myfirstsmartphone.AppInfo
import com.myfirstsmartphone.R

class AppAdapter(
    private val appList: List<AppInfo>,
    preselected: Set<String>
) : RecyclerView.Adapter<AppAdapter.ViewHolder>() {

    // Guardamos las apps seleccionadas en un Set (no permite duplicados)
    private val selected = preselected.toMutableSet()

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val checkBox: CheckBox = view.findViewById(R.id.checkBox)
        val tvName: TextView = view.findViewById(R.id.tvAppName)
        val tvPkg: TextView = view.findViewById(R.id.tvPackageName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_app, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val app = appList[position]
        holder.tvName.text = app.appName
        holder.tvPkg.text = app.packageName

        // Evitar que se dispare el listener al reciclar la vista
        holder.checkBox.setOnCheckedChangeListener(null)
        holder.checkBox.isChecked = selected.contains(app.packageName)

        // Listener para saber si el usuario marca o desmarca
        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                selected.add(app.packageName)
            } else {
                selected.remove(app.packageName)
            }
        }
    }

    override fun getItemCount(): Int = appList.size

    // Función que usa AdminActivity para obtener las apps marcadas antes de guardar
    fun getSelectedPackages(): Set<String> = selected
}