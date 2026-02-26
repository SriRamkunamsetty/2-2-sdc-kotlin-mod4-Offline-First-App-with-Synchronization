package sriram.offline_firstappwithsynchronization.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import sriram.offline_firstappwithsynchronization.data.local.NoteEntity
import sriram.offline_firstappwithsynchronization.databinding.ItemNoteBinding

class NoteAdapter : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

    private var notes = listOf<NoteEntity>()

    fun submitList(list: List<NoteEntity>) {
        notes = list
        notifyDataSetChanged()
    }

    inner class NoteViewHolder(val binding: ItemNoteBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val binding = ItemNoteBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return NoteViewHolder(binding)
    }

    override fun getItemCount() = notes.size

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val note = notes[position]
        holder.binding.tvTitle.text = note.title
        holder.binding.tvContent.text = note.content
        holder.binding.tvStatus.text =
            if (note.isSynced) "SYNCED" else "UNSYNCED"
    }
}