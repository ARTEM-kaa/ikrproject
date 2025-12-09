package com.example.ikrproject.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ikrproject.R
import com.example.ikrproject.ui.adapter.BookAdapter
import com.example.ikrproject.ui.viewmodel.BookViewModel

class BookListFragment : Fragment() {
    private lateinit var viewModel: BookViewModel
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var adapter: BookAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_book_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recycler_view)
        progressBar = view.findViewById(R.id.progress_bar)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        viewModel = ViewModelProvider(this).get(BookViewModel::class.java)

        adapter = BookAdapter(emptyList()) { book ->
            viewModel.selectBook(book)
            showBookDetails(book)
        }
        recyclerView.adapter = adapter

        viewModel.books.observe(viewLifecycleOwner) { books ->
            adapter.updateBooks(books)
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
    }

    private fun showBookDetails(book: com.example.ikrproject.domain.Book) {
        androidx.appcompat.app.AlertDialog.Builder(requireContext())
            .setTitle(book.title)
            .setMessage("""
                📖 Author: ${book.author}
                📚 Genre: ${book.genre}
                📅 Year: ${book.year}
                📄 Pages: ${book.pages}
                
                ${book.description}
            """.trimIndent())
            .setPositiveButton("OK") { dialog, _ ->
                dialog.dismiss()
                viewModel.clearSelection()
            }
            .create()
            .show()
    }
}