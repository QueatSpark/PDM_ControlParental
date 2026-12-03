package com.myfirstsmartphone.adapter

import AppInfo
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.myfirstsmartphone.R

class AppAdapter(
    private val appList: List<AppInfo>,
    preselected: Set<String>
) : RecyclerView.Adapter<AppAdapter.ViewHolder>() {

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
        holder.checkBox.isChecked = selected.contains(app.packageName)

        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                selected.add(app.packageName)
            } else {
                selected.remove(app.packageName)
            }
        }
    }

    override fun getItemCount(): Int = appList.size

    fun getSelectedPackages(): Set<String> = selected
}
