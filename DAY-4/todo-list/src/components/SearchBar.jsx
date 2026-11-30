
function SearchBar({ search, setSearch }) {
  return (
    <div className="search-section">
      <input
        type="text"
        placeholder="Enter a search"
        value={search}
        onChange={(e) => setSearch(e.target.value)}
      />
    </div>
  );
}

export default SearchBar;
